export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Placement {
  id: string;
  accountId: string;
  approvedBy: string;
  channel?: string;
  feeAmount: number;
  branchCode: string;
  limitAmount?: number;
  customerId: string;
  dueDate: string;
  ratePercent?: number;
  externalId: string;
  note: string;
  riskBand?: string;
  expiryDate: string;
  term: number;
  priority?: number;
  createdAt: string;
  reasonCode: string;
  region?: string;
  reference: string;
  attempts: number;
  productCode?: string;
  currency: string;
  status: string;
  score?: number;
  effectiveDate: string;
  updatedAt: string;
  amount?: number;
  active: boolean;
}
