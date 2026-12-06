export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface RiskScore {
  id: string;
  term: number;
  limitAmount: number;
  reference?: string;
  createdAt: string;
  active: boolean;
  accountId?: string;
  currency: string;
  ratePercent: number;
  region?: string;
  dueDate: string;
  riskBand: string;
  feeAmount?: number;
  note: string;
  effectiveDate: string;
  productCode?: string;
  updatedAt: string;
  branchCode: string;
  channel?: string;
  reasonCode: string;
  expiryDate: string;
  attempts?: number;
  status: string;
  customerId: string;
  externalId?: string;
  approvedBy: string;
  amount: number;
  priority?: number;
  score: number;
}
