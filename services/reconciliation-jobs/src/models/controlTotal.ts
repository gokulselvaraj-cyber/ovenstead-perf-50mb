export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface ControlTotal {
  id: string;
  term: number;
  status: string;
  reference?: string;
  accountId: string;
  expiryDate: string;
  createdAt?: string;
  active: boolean;
  currency: string;
  externalId?: string;
  riskBand: string;
  limitAmount: number;
  note?: string;
  dueDate: string;
  productCode: string;
  channel?: string;
  region: string;
  score: number;
  priority?: number;
  branchCode: string;
  reasonCode: string;
  amount?: number;
  approvedBy: string;
  feeAmount: number;
  attempts?: number;
  customerId: string;
  effectiveDate: string;
  ratePercent?: number;
  updatedAt: string;
}
