export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CardLimit {
  id: string;
  active: boolean;
  reference: string;
  priority?: number;
  effectiveDate: string;
  accountId: string;
  feeAmount?: number;
  productCode: string;
  ratePercent: number;
  approvedBy?: string;
  reasonCode: string;
  updatedAt: string;
  expiryDate?: string;
  status: string;
  note: string;
  score?: number;
  customerId: string;
  dueDate: string;
  limitAmount?: number;
  channel: string;
  region: string;
  riskBand?: string;
  branchCode: string;
  externalId: string;
  amount?: number;
  createdAt: string;
  attempts: number;
  currency?: string;
  term: number;
}
