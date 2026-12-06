export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Queue {
  id: string;
  updatedAt: string;
  status: string;
  amount?: number;
  createdAt: string;
  customerId: string;
  riskBand?: string;
  term: number;
  score: number;
  region?: string;
  expiryDate: string;
  externalId: string;
  approvedBy?: string;
  reasonCode: string;
  accountId: string;
  effectiveDate?: string;
  dueDate: string;
  branchCode: string;
  feeAmount?: number;
  limitAmount: number;
  productCode: string;
  ratePercent?: number;
  active: boolean;
  note: string;
  reference?: string;
  attempts: number;
  priority: number;
  currency?: string;
  channel: string;
}
