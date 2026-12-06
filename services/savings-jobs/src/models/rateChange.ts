export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface RateChange {
  id: string;
  channel: string;
  note: string;
  reasonCode?: string;
  effectiveDate: string;
  ratePercent: number;
  limitAmount?: number;
  branchCode: string;
  region: string;
  updatedAt?: string;
  approvedBy: string;
  customerId: string;
  reference?: string;
  expiryDate: string;
  accountId: string;
  riskBand?: string;
  amount: number;
  active: boolean;
  feeAmount?: number;
  attempts: number;
  term: number;
  score?: number;
  status: string;
  createdAt: string;
  dueDate?: string;
  externalId: string;
  productCode: string;
  priority?: number;
  currency: string;
}
